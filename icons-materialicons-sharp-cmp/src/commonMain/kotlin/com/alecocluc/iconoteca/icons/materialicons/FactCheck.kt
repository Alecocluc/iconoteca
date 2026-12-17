package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FactCheck: ImageVector
    get() {
        if (_FactCheck != null) {
            return _FactCheck!!
        }
        _FactCheck = ImageVector.Builder(
            name = "FactCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(20f)
                verticalLineTo(3f)
                horizontalLineTo(2f)
                close()
                moveToRelative(8f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4.82f, 6f)
                lineTo(12f, 12.16f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(1.41f, 1.42f)
                lineTo(17.99f, 9f)
                lineToRelative(1.42f, 1.42f)
                lineTo(14.82f, 15f)
                close()
            }
        }.build()
        return _FactCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FactCheck: ImageVector? = null
