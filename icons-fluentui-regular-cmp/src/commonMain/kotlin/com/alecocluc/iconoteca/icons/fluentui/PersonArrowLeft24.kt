package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonArrowLeft24: ImageVector
    get() {
        if (_PersonArrowLeft24 != null) {
            return _PersonArrowLeft24!!
        }
        _PersonArrowLeft24 = ImageVector.Builder(
            name = "PersonArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-5.48f, 2f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 0.66f, 0.29f, 1.29f, 0.79f, 1.71f)
                curveTo(5.55f, 19.95f, 7.44f, 20.5f, 10f, 20.5f)
                curveToRelative(0.6f, 0f, 1.16f, -0.03f, 1.69f, -0.09f)
                curveToRelative(0.25f, 0.5f, 0.56f, 0.96f, 0.93f, 1.38f)
                curveToRelative(-0.8f, 0.14f, -1.68f, 0.21f, -2.62f, 0.21f)
                curveToRelative(-2.89f, 0f, -5.13f, -0.66f, -6.7f, -2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.16f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15.01f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.77f)
                close()
                moveToRelative(4.7f, 0.59f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-2.52f, 2.51f)
                lineToRelative(-0.04f, 0.05f)
                lineToRelative(-0.03f, 0.06f)
                lineToRelative(-0.03f, 0.08f)
                lineToRelative(-0.01f, 0.04f)
                lineToRelative(-0.02f, 0.09f)
                verticalLineToRelative(0.09f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.02f, 0.04f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(2.52f, 2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, -0.63f)
                lineToRelative(-0.06f, -0.07f)
                lineTo(15.7f, 18f)
                horizontalLineToRelative(4.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.5f)
                horizontalLineToRelative(-4.88f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, -0.63f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowLeft24: ImageVector? = null
