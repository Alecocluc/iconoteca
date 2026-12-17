package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Code: ImageVector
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
            ) {
                moveTo(71.68f, 97.22f)
                lineTo(34.74f, 128f)
                lineToRelative(36.94f, 30.78f)
                arcToRelative(12f, 12f, 0f, true, true, -15.36f, 18.44f)
                lineToRelative(-48f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -18.44f)
                lineToRelative(48f, -40f)
                arcTo(12f, 12f, 0f, false, true, 71.68f, 97.22f)
                close()
                moveToRelative(176f, 21.56f)
                lineToRelative(-48f, -40f)
                arcToRelative(12f, 12f, 0f, true, false, -15.36f, 18.44f)
                lineTo(221.26f, 128f)
                lineToRelative(-36.94f, 30.78f)
                arcToRelative(12f, 12f, 0f, true, false, 15.36f, 18.44f)
                lineToRelative(48f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -18.44f)
                close()
                moveTo(164.1f, 28.72f)
                arcToRelative(12f, 12f, 0f, false, false, -15.38f, 7.18f)
                lineToRelative(-64f, 176f)
                arcToRelative(12f, 12f, 0f, false, false, 7.18f, 15.37f)
                arcTo(11.79f, 11.79f, 0f, false, false, 96f, 228f)
                arcToRelative(12f, 12f, 0f, false, false, 11.28f, -7.9f)
                lineToRelative(64f, -176f)
                arcTo(12f, 12f, 0f, false, false, 164.1f, 28.72f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
