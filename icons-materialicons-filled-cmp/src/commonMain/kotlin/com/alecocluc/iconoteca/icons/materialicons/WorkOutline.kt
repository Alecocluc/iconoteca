package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.WorkOutline: ImageVector
    get() {
        if (_WorkOutline != null) {
            return _WorkOutline!!
        }
        _WorkOutline = ImageVector.Builder(
            name = "WorkOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                verticalLineTo(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                close()
                moveTo(4f, 8f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                close()
                moveToRelative(16f, -2f)
                curveToRelative(1.11f, 0f, 2f, 0.89f, 2f, 2f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.11f, -0.89f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, -0.89f, -2f, -2f)
                lineToRelative(0.01f, -11f)
                curveToRelative(0f, -1.11f, 0.88f, -2f, 1.99f, -2f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.11f, 0.89f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.11f, 0f, 2f, 0.89f, 2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _WorkOutline!!
    }

@Suppress("ObjectPropertyName")
private var _WorkOutline: ImageVector? = null
