package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vapor: ImageVector
    get() {
        if (_Vapor != null) {
            return _Vapor!!
        }
        _Vapor = ImageVector.Builder(
            name = "Vapor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.75f, 13.908f)
                verticalLineToRelative(1.56f)
                lineTo(12f, 24f)
                lineTo(1.25f, 15.468f)
                verticalLineToRelative(-1.56f)
                lineTo(12f, 22.44f)
                lineToRelative(10.75f, -8.532f)
                close()
                moveTo(12f, 17.267f)
                lineTo(1.25f, 8.824f)
                lineTo(12f, 0f)
                lineToRelative(10.75f, 8.824f)
                lineTo(12f, 17.267f)
                close()
                moveToRelative(0.356f, -4.635f)
                arcToRelative(3.193f, 3.193f, 0f, false, false, 3.193f, -3.193f)
                arcToRelative(3.185f, 3.185f, 0f, false, false, -3.029f, -3.176f)
                lineToRelative(0.001f, -0.016f)
                lineToRelative(-4.514f, -0.427f)
                lineToRelative(1.205f, 4.102f)
                arcToRelative(3.184f, 3.184f, 0f, false, false, 3.144f, 2.71f)
                close()
                moveTo(12f, 20.269f)
                lineTo(1.25f, 11.737f)
                verticalLineToRelative(1.533f)
                lineTo(12f, 21.802f)
                lineToRelative(10.75f, -8.532f)
                verticalLineToRelative(-1.533f)
                lineTo(12f, 20.269f)
                close()
                moveToRelative(0f, -2.366f)
                lineTo(1.25f, 9.46f)
                verticalLineToRelative(1.64f)
                lineTo(12f, 19.63f)
                lineToRelative(10.75f, -8.532f)
                verticalLineTo(9.46f)
                lineTo(12f, 17.903f)
                close()
            }
        }.build()
        return _Vapor!!
    }

@Suppress("ObjectPropertyName")
private var _Vapor: ImageVector? = null
