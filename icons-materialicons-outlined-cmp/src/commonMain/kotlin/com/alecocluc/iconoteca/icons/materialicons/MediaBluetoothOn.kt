package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MediaBluetoothOn: ImageVector
    get() {
        if (_MediaBluetoothOn != null) {
            return _MediaBluetoothOn!!
        }
        _MediaBluetoothOn = ImageVector.Builder(
            name = "MediaBluetoothOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 3f)
                lineToRelative(0.01f, 10.55f)
                curveToRelative(-0.6f, -0.34f, -1.28f, -0.55f, -2f, -0.55f)
                arcToRelative(4.001f, 4.001f, 0f, true, false, 0f, 8f)
                curveTo(9.23f, 21f, 11f, 19.21f, 11f, 17f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                close()
                moveToRelative(12f, 9.43f)
                lineTo(17.57f, 9f)
                horizontalLineToRelative(-0.6f)
                verticalLineToRelative(4.55f)
                lineToRelative(-2.75f, -2.75f)
                lineToRelative(-0.85f, 0.85f)
                lineTo(16.73f, 15f)
                lineToRelative(-3.35f, 3.35f)
                lineToRelative(0.85f, 0.85f)
                lineToRelative(2.75f, -2.75f)
                verticalLineTo(21f)
                horizontalLineToRelative(0.6f)
                lineTo(21f, 17.57f)
                lineTo(18.42f, 15f)
                lineTo(21f, 12.43f)
                close()
                moveToRelative(-2.83f, -1.13f)
                lineToRelative(1.13f, 1.13f)
                lineToRelative(-1.13f, 1.13f)
                verticalLineTo(11.3f)
                close()
                moveToRelative(1.13f, 6.27f)
                lineToRelative(-1.13f, 1.13f)
                verticalLineToRelative(-2.26f)
                lineToRelative(1.13f, 1.13f)
                close()
            }
        }.build()
        return _MediaBluetoothOn!!
    }

@Suppress("ObjectPropertyName")
private var _MediaBluetoothOn: ImageVector? = null
