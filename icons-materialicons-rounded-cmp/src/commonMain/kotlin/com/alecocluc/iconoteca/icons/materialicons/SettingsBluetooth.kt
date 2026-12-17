package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsBluetooth: ImageVector
    get() {
        if (_SettingsBluetooth != null) {
            return _SettingsBluetooth!!
        }
        _SettingsBluetooth = ImageVector.Builder(
            name = "SettingsBluetooth",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.41f, 10f)
                lineTo(17f, 6.42f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineTo(12.21f, 0.21f)
                arcToRelative(0.705f, 0.705f, 0f, false, false, -0.5f, -0.21f)
                curveToRelative(-0.39f, 0f, -0.71f, 0.32f, -0.71f, 0.71f)
                verticalLineToRelative(6.88f)
                lineTo(7.11f, 3.71f)
                arcTo(0.996f, 0.996f, 0f, true, false, 5.7f, 5.12f)
                lineTo(10.59f, 10f)
                lineTo(5.7f, 14.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(11f, 12.41f)
                verticalLineToRelative(6.88f)
                curveToRelative(0f, 0.39f, 0.32f, 0.71f, 0.71f, 0.71f)
                curveToRelative(0.19f, 0f, 0.37f, -0.07f, 0.5f, -0.21f)
                lineTo(17f, 15f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineTo(13.41f, 10f)
                close()
                moveTo(13f, 3.83f)
                lineToRelative(1.88f, 1.88f)
                lineTo(13f, 7.59f)
                verticalLineTo(3.83f)
                close()
                moveToRelative(0f, 12.34f)
                verticalLineToRelative(-3.76f)
                lineToRelative(1.88f, 1.88f)
                lineTo(13f, 16.17f)
                close()
            }
        }.build()
        return _SettingsBluetooth!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsBluetooth: ImageVector? = null
