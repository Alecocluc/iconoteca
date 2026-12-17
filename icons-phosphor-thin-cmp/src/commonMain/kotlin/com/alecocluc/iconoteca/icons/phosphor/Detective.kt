package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Detective: ImageVector
    get() {
        if (_Detective != null) {
            return _Detective!!
        }
        _Detective = ImageVector.Builder(
            name = "Detective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 116f)
                horizontalLineTo(218f)
                lineTo(169.35f, 49f)
                arcToRelative(12f, 12f, 0f, false, false, -19f, -0.51f)
                lineTo(137.45f, 63.38f)
                lineToRelative(-0.1f, 0.12f)
                arcToRelative(12f, 12f, 0f, false, true, -18.7f, 0f)
                lineToRelative(-0.1f, -0.12f)
                lineTo(105.66f, 48.44f)
                arcToRelative(12f, 12f, 0f, false, false, -19f, 0.51f)
                lineTo(38f, 116f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(248f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(93.13f, 53.65f)
                arcTo(4f, 4f, 0f, false, true, 96.26f, 52f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, 1.5f)
                lineToRelative(0.1f, 0.12f)
                lineToRelative(12.89f, 14.94f)
                arcTo(19.86f, 19.86f, 0f, false, false, 128f, 76f)
                horizontalLineToRelative(0f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 15.55f, -7.44f)
                lineToRelative(12.89f, -14.94f)
                lineToRelative(0.1f, -0.12f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, 3.2f, -1.5f)
                arcToRelative(4f, 4f, 0f, false, true, 3.13f, 1.65f)
                lineTo(208.15f, 116f)
                horizontalLineTo(47.85f)
                close()
                moveTo(180f, 148f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                horizontalLineTo(108f)
                arcToRelative(32f, 32f, 0f, true, false, -1f, 8f)
                horizontalLineToRelative(42f)
                arcToRelative(32f, 32f, 0f, true, false, 31f, -40f)
                close()
                moveTo(76f, 204f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 76f, 204f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 180f, 204f)
                close()
            }
        }.build()
        return _Detective!!
    }

@Suppress("ObjectPropertyName")
private var _Detective: ImageVector? = null
