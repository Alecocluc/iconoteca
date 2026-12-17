package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EditRoad: ImageVector
    get() {
        if (_EditRoad != null) {
            return _EditRoad!!
        }
        _EditRoad = ImageVector.Builder(
            name = "EditRoad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15.55f, 17.42f)
                verticalLineToRelative(1.03f)
                horizontalLineToRelative(1.03f)
                lineTo(20.03f, 15f)
                lineTo(19f, 13.97f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7.9f)
                lineToRelative(2f, -2f)
                close()
                moveTo(4f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(16f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(12.56f, -3.41f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, -2.12f, 0f)
                lineTo(14f, 16.73f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.27f)
                lineToRelative(5.29f, -5.29f)
                curveToRelative(0.59f, -0.59f, 0.59f, -1.54f, 0f, -2.12f)
                close()
                moveToRelative(-5.98f, 5.86f)
                horizontalLineToRelative(-1.03f)
                verticalLineToRelative(-1.03f)
                lineTo(19f, 13.97f)
                lineTo(20.03f, 15f)
                lineToRelative(-3.45f, 3.45f)
                close()
            }
        }.build()
        return _EditRoad!!
    }

@Suppress("ObjectPropertyName")
private var _EditRoad: ImageVector? = null
