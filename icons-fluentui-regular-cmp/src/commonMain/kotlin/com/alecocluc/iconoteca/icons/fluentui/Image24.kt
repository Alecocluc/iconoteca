package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Image24: ImageVector
    get() {
        if (_Image24 != null) {
            return _Image24!!
        }
        _Image24 = ImageVector.Builder(
            name = "Image24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0.58f, 16.4f)
                lineToRelative(-5.8f, -5.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, -0.07f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-5.81f, 5.7f)
                curveToRelative(0.18f, 0.06f, 0.38f, 0.09f, 0.58f, 0.09f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.2f, 0f, 0.4f, -0.03f, 0.58f, -0.1f)
                lineToRelative(-5.8f, -5.69f)
                lineToRelative(5.8f, 5.7f)
                close()
                moveToRelative(-0.58f, -14.9f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.2f, 0.04f, 0.4f, 0.1f, 0.6f)
                lineToRelative(5.83f, -5.7f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.02f, -0.12f)
                lineToRelative(0.12f, 0.11f)
                lineToRelative(5.83f, 5.7f)
                curveToRelative(0.06f, -0.18f, 0.1f, -0.38f, 0.1f, -0.59f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveToRelative(-2.5f, 2f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _Image24!!
    }

@Suppress("ObjectPropertyName")
private var _Image24: ImageVector? = null
