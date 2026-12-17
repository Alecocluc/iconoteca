package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudCheck: ImageVector
    get() {
        if (_CloudCheck != null) {
            return _CloudCheck!!
        }
        _CloudCheck = ImageVector.Builder(
            name = "CloudCheck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 42f)
                arcTo(86.11f, 86.11f, 0f, false, false, 82.43f, 90.88f)
                arcTo(62f, 62f, 0f, true, false, 72f, 214f)
                horizontalLineToRelative(88f)
                arcToRelative(86f, 86f, 0f, false, false, 0f, -172f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(72f)
                arcToRelative(50f, 50f, 0f, false, true, 0f, -100f)
                arcToRelative(50.67f, 50.67f, 0f, false, true, 5.91f, 0.35f)
                arcTo(85.61f, 85.61f, 0f, false, false, 74f, 128f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(74f, 74f, 0f, true, true, 74f, 74f)
                close()
                moveToRelative(36.24f, -94.24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(144f, 151.51f)
                lineToRelative(43.76f, -43.75f)
                arcTo(6f, 6f, 0f, false, true, 196.24f, 107.76f)
                close()
            }
        }.build()
        return _CloudCheck!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCheck: ImageVector? = null
