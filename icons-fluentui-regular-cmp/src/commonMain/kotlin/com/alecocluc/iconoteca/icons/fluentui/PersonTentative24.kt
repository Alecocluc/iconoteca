package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTentative24: ImageVector
    get() {
        if (_PersonTentative24 != null) {
            return _PersonTentative24!!
        }
        _PersonTentative24 = ImageVector.Builder(
            name = "PersonTentative24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.31f, 15.5f)
                curveToRelative(0.18f, -0.53f, 0.42f, -1.04f, 0.71f, -1.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 1.1f, 0.48f, 2.14f, 1.3f, 2.85f)
                curveToRelative(1.57f, 1.34f, 3.81f, 2f, 6.7f, 2f)
                curveToRelative(0.94f, 0f, 1.82f, -0.07f, 2.62f, -0.2f)
                arcToRelative(6.43f, 6.43f, 0f, false, true, -0.93f, -1.39f)
                curveToRelative(-0.53f, 0.06f, -1.1f, 0.1f, -1.69f, 0.1f)
                curveToRelative(-2.56f, 0f, -4.45f, -0.57f, -5.71f, -1.65f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.79f, -1.7f)
                verticalLineToRelative(-0.91f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.06f)
                close()
                moveTo(15f, 7f)
                arcTo(5f, 5f, 0f, true, false, 5f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6.5f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(10.94f, 5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 12f, 17.44f)
                lineTo(17.44f, 12f)
                close()
                moveToRelative(-4.32f, 8.82f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.83f, -1.55f)
                lineToRelative(6.98f, -6.98f)
                curveToRelative(0.56f, 0.2f, 1.09f, 0.47f, 1.55f, 0.83f)
                lineToRelative(-7.7f, 7.7f)
                close()
                moveToRelative(1.06f, 1.06f)
                curveToRelative(0.46f, 0.36f, 0.99f, 0.64f, 1.55f, 0.83f)
                lineToRelative(6.98f, -6.98f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -0.83f, -1.55f)
                lineToRelative(-7.7f, 7.7f)
                close()
                moveTo(23f, 17.56f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17.56f, 23f)
                lineTo(23f, 17.56f)
                close()
            }
        }.build()
        return _PersonTentative24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTentative24: ImageVector? = null
