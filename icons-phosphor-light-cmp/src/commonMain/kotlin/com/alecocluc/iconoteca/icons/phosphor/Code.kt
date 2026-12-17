package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Code: ImageVector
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
                moveTo(67.84f, 92.61f)
                lineTo(25.37f, 128f)
                lineToRelative(42.47f, 35.39f)
                arcToRelative(6f, 6f, 0f, true, true, -7.68f, 9.22f)
                lineToRelative(-48f, -40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -9.22f)
                lineToRelative(48f, -40f)
                arcToRelative(6f, 6f, 0f, false, true, 7.68f, 9.22f)
                close()
                moveToRelative(176f, 30.78f)
                lineToRelative(-48f, -40f)
                arcToRelative(6f, 6f, 0f, true, false, -7.68f, 9.22f)
                lineTo(230.63f, 128f)
                lineToRelative(-42.47f, 35.39f)
                arcToRelative(6f, 6f, 0f, true, false, 7.68f, 9.22f)
                lineToRelative(48f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -9.22f)
                close()
                moveToRelative(-81.79f, -89f)
                arcTo(6f, 6f, 0f, false, false, 154.36f, 38f)
                lineToRelative(-64f, 176f)
                arcTo(6f, 6f, 0f, false, false, 94f, 221.64f)
                arcToRelative(6.15f, 6.15f, 0f, false, false, 2f, 0.36f)
                arcToRelative(6f, 6f, 0f, false, false, 5.64f, -3.95f)
                lineToRelative(64f, -176f)
                arcTo(6f, 6f, 0f, false, false, 162.05f, 34.36f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
