package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageProhibited24: ImageVector
    get() {
        if (_ImageProhibited24 != null) {
            return _ImageProhibited24!!
        }
        _ImageProhibited24 = ImageVector.Builder(
            name = "ImageProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(0f, -1.5f)
                curveToRelative(-0.83f, 0f, -1.6f, -0.25f, -2.25f, -0.7f)
                lineToRelative(5.56f, -5.55f)
                arcToRelative(4f, 4f, 0f, false, true, -3.3f, 6.25f)
                close()
                moveTo(3.2f, 8.75f)
                arcToRelative(4f, 4f, 0f, false, true, 5.56f, -5.56f)
                lineTo(3.18f, 8.75f)
                close()
                moveToRelative(13.3f, -0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(6.5f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 5.48f, -10f)
                horizontalLineToRelative(5.77f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.63f, -0.18f, 1.21f, -0.49f, 1.7f)
                lineToRelative(-6.93f, -6.8f)
                lineToRelative(-0.13f, -0.12f)
                curveToRelative(-0.83f, -0.7f, -2.06f, -0.7f, -2.9f, 0f)
                lineToRelative(-0.13f, 0.12f)
                lineToRelative(-6.93f, 6.8f)
                curveToRelative(-0.31f, -0.49f, -0.49f, -1.07f, -0.49f, -1.7f)
                verticalLineToRelative(-5.77f)
                arcTo(6.47f, 6.47f, 0f, false, false, 6.5f, 13f)
                close()
                moveToRelative(7f, -4.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                close()
                moveToRelative(-1.94f, 5.4f)
                lineToRelative(-0.09f, 0.07f)
                lineToRelative(-6.92f, 6.8f)
                curveToRelative(0.5f, 0.3f, 1.08f, 0.48f, 1.7f, 0.48f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.62f, 0f, 1.2f, -0.18f, 1.7f, -0.48f)
                lineToRelative(-6.92f, -6.8f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.87f, 0f)
                close()
            }
        }.build()
        return _ImageProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageProhibited24: ImageVector? = null
