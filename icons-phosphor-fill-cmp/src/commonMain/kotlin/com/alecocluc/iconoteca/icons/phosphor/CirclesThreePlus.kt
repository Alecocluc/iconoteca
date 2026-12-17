package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CirclesThreePlus: ImageVector
    get() {
        if (_CirclesThreePlus != null) {
            return _CirclesThreePlus!!
        }
        _CirclesThreePlus = ImageVector.Builder(
            name = "CirclesThreePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 80f)
                arcTo(40f, 40f, 0f, true, true, 80f, 40f)
                arcTo(40f, 40f, 0f, false, true, 120f, 80f)
                close()
                moveToRelative(56f, 40f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcTo(40f, 40f, 0f, false, false, 176f, 120f)
                close()
                moveTo(80f, 136f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 80f, 136f)
                close()
                moveToRelative(128f, 32f)
                horizontalLineTo(184f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _CirclesThreePlus!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThreePlus: ImageVector? = null
