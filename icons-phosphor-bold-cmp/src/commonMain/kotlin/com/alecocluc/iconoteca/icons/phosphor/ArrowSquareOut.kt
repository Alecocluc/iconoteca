package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowSquareOut: ImageVector
    get() {
        if (_ArrowSquareOut != null) {
            return _ArrowSquareOut!!
        }
        _ArrowSquareOut = ImageVector.Builder(
            name = "ArrowSquareOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 104f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(69f)
                lineToRelative(-59.51f, 59.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(187f, 52f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveToRelative(-44f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(64f)
                horizontalLineTo(52f)
                verticalLineTo(84f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 80f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                arcTo(12f, 12f, 0f, false, false, 184f, 128f)
                close()
            }
        }.build()
        return _ArrowSquareOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareOut: ImageVector? = null
