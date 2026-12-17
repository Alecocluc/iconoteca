package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.BrunchDining: ImageVector
    get() {
        if (_BrunchDining != null) {
            return _BrunchDining!!
        }
        _BrunchDining = ImageVector.Builder(
            name = "BrunchDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-2.49f, 14f)
                horizontalLineTo(2.49f)
                curveToRelative(-0.27f, 0f, -0.49f, -0.22f, -0.49f, -0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.49f, 0.5f)
                close()
                moveTo(18f, 15.89f)
                lineToRelative(-0.4f, -0.42f)
                arcToRelative(5.852f, 5.852f, 0f, false, true, -1.6f, -4f)
                verticalLineTo(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(9.51f)
                curveToRelative(0f, 1.46f, -0.54f, 2.87f, -1.53f, 3.94f)
                lineToRelative(-0.47f, 0.52f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6.11f)
                close()
                moveTo(7f, 16f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _BrunchDining!!
    }

@Suppress("ObjectPropertyName")
private var _BrunchDining: ImageVector? = null
