package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsIn: ImageVector
    get() {
        if (_ArrowsIn != null) {
            return _ArrowsIn!!
        }
        _ArrowsIn = ImageVector.Builder(
            name = "ArrowsIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 104f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(75f)
                lineToRelative(35.51f, -35.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(181f, 92f)
                horizontalLineToRelative(11f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(152f)
                arcTo(12f, 12f, 0f, false, true, 140f, 104f)
                close()
                moveToRelative(-36f, 36f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(75f)
                lineTo(39.51f, 199.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(92f, 181f)
                verticalLineToRelative(11f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 104f, 140f)
                close()
                moveToRelative(77f, 24f)
                horizontalLineToRelative(11f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(181f)
                lineToRelative(35.51f, 35.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(104f, 52f)
                arcTo(12f, 12f, 0f, false, false, 92f, 64f)
                verticalLineTo(75f)
                lineTo(56.49f, 39.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(75f, 92f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 104f, 52f)
                close()
            }
        }.build()
        return _ArrowsIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsIn: ImageVector? = null
