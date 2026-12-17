package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageProhibited24: ImageVector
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
                moveToRelative(1.3f, 3.94f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -1.5f, -0.71f)
                verticalLineToRelative(5.77f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineToRelative(-5.77f)
                curveToRelative(0.3f, 0.46f, 0.53f, 0.97f, 0.7f, 1.5f)
                horizontalLineToRelative(5.07f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.2f, -0.04f, 0.4f, -0.1f, 0.6f)
                lineToRelative(-5.83f, -5.7f)
                lineToRelative(-0.12f, -0.12f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.02f, 0.11f)
                lineToRelative(-5.83f, 5.7f)
                curveToRelative(-0.06f, -0.18f, -0.1f, -0.38f, -0.1f, -0.59f)
                verticalLineToRelative(-5.06f)
                close()
                moveToRelative(8.02f, 1.02f)
                lineToRelative(5.81f, 5.7f)
                curveToRelative(-0.18f, 0.06f, -0.38f, 0.09f, -0.58f, 0.09f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.03f, -0.58f, -0.1f)
                lineToRelative(5.8f, -5.69f)
                lineToRelative(0.09f, -0.07f)
                curveToRelative(0.29f, -0.2f, 0.7f, -0.18f, 0.96f, 0.07f)
                close()
                moveToRelative(4.98f, -4.96f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
                moveToRelative(-3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
            }
        }.build()
        return _ImageProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageProhibited24: ImageVector? = null
