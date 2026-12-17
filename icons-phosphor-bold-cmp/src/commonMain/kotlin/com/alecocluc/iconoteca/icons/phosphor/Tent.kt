package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tent: ImageVector
    get() {
        if (_Tent != null) {
            return _Tent!!
        }
        _Tent = ImageVector.Builder(
            name = "Tent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255f, 195.13f)
                lineToRelative(-64f, -144f)
                arcTo(12f, 12f, 0f, false, false, 180f, 44f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, -10.85f, 6.9f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -0.12f, 0.23f)
                lineTo(65f, 51.3f)
                arcToRelative(0.08f, 0.08f, 0f, false, false, 0f, 0f)
                lineTo(1f, 195.13f)
                arcTo(12f, 12f, 0f, false, false, 12f, 212f)
                horizontalLineTo(244f)
                arcToRelative(12f, 12f, 0f, false, false, 11f, -16.87f)
                close()
                moveTo(64f, 112.55f)
                verticalLineTo(188f)
                horizontalLineTo(30.46f)
                close()
                moveTo(88f, 188f)
                verticalLineTo(112.55f)
                lineTo(121.54f, 188f)
                close()
                moveToRelative(59.8f, 0f)
                lineTo(94.47f, 68f)
                horizontalLineTo(172.2f)
                lineToRelative(53.34f, 120f)
                close()
            }
        }.build()
        return _Tent!!
    }

@Suppress("ObjectPropertyName")
private var _Tent: ImageVector? = null
