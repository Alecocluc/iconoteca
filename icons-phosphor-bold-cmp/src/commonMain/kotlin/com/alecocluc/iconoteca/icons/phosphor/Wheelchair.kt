package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Wheelchair: ImageVector
    get() {
        if (_Wheelchair != null) {
            return _Wheelchair!!
        }
        _Wheelchair = ImageVector.Builder(
            name = "Wheelchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.14f, 187.54f)
                arcToRelative(12f, 12f, 0f, false, false, -15.6f, -6.68f)
                lineToRelative(-9.75f, 3.9f)
                lineToRelative(-27.06f, -54.13f)
                arcTo(12f, 12f, 0f, false, false, 192f, 124f)
                horizontalLineTo(116f)
                verticalLineTo(108f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(116f)
                verticalLineTo(81.94f)
                arcToRelative(36f, 36f, 0f, true, false, -24f, 0f)
                verticalLineToRelative(4.75f)
                arcToRelative(76f, 76f, 0f, true, false, 92.21f, 97.06f)
                arcToRelative(12f, 12f, 0f, true, false, -22.8f, -7.5f)
                arcTo(52f, 52f, 0f, true, true, 92f, 112f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(80.58f)
                lineToRelative(28.68f, 57.37f)
                arcToRelative(12f, 12f, 0f, false, false, 15.19f, 5.77f)
                lineToRelative(20f, -8f)
                arcTo(12f, 12f, 0f, false, false, 255.14f, 187.54f)
                close()
                moveTo(104f, 36f)
                arcTo(12f, 12f, 0f, true, true, 92f, 48f)
                arcTo(12f, 12f, 0f, false, true, 104f, 36f)
                close()
            }
        }.build()
        return _Wheelchair!!
    }

@Suppress("ObjectPropertyName")
private var _Wheelchair: ImageVector? = null
