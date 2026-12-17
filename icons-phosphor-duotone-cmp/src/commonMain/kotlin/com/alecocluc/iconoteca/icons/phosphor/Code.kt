package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                lineToRelative(-48f, 40f)
                horizontalLineTo(64f)
                lineTo(16f, 128f)
                lineTo(64f, 88f)
                horizontalLineTo(192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(69.12f, 94.15f)
                lineTo(28.5f, 128f)
                lineToRelative(40.62f, 33.85f)
                arcToRelative(8f, 8f, 0f, true, true, -10.24f, 12.29f)
                lineToRelative(-48f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -12.29f)
                lineToRelative(48f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 10.24f, 12.3f)
                close()
                moveToRelative(176f, 27.7f)
                lineToRelative(-48f, -40f)
                arcToRelative(8f, 8f, 0f, true, false, -10.24f, 12.3f)
                lineTo(227.5f, 128f)
                lineToRelative(-40.62f, 33.85f)
                arcToRelative(8f, 8f, 0f, true, false, 10.24f, 12.29f)
                lineToRelative(48f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -12.29f)
                close()
                moveTo(162.73f, 32.48f)
                arcToRelative(8f, 8f, 0f, false, false, -10.25f, 4.79f)
                lineToRelative(-64f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, 4.79f, 10.26f)
                arcTo(8.14f, 8.14f, 0f, false, false, 96f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.52f, -5.27f)
                lineToRelative(64f, -176f)
                arcTo(8f, 8f, 0f, false, false, 162.73f, 32.48f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
