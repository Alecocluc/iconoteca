package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tauri: ImageVector
    get() {
        if (_Tauri != null) {
            return _Tauri!!
        }
        _Tauri = ImageVector.Builder(
            name = "Tauri",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.912f, 0f)
                arcToRelative(8.72f, 8.72f, 0f, false, false, -8.308f, 6.139f)
                curveToRelative(1.05f, -0.515f, 2.18f, -0.845f, 3.342f, -0.976f)
                curveToRelative(2.415f, -3.363f, 7.4f, -3.412f, 9.88f, -0.097f)
                curveToRelative(2.48f, 3.315f, 1.025f, 8.084f, -2.883f, 9.45f)
                arcToRelative(6.131f, 6.131f, 0f, false, true, -0.3f, 2.762f)
                arcToRelative(8.72f, 8.72f, 0f, false, false, 3.01f, -1.225f)
                arcTo(8.72f, 8.72f, 0f, false, false, 13.913f, 0f)
                close()
                moveToRelative(0.082f, 6.451f)
                arcToRelative(2.284f, 2.284f, 0f, true, false, -0.15f, 4.566f)
                arcToRelative(2.284f, 2.284f, 0f, false, false, 0.15f, -4.566f)
                close()
                moveToRelative(-5.629f, 0.27f)
                arcToRelative(8.72f, 8.72f, 0f, false, false, -3.031f, 1.235f)
                arcToRelative(8.72f, 8.72f, 0f, true, false, 13.06f, 9.9131f)
                arcToRelative(10.173f, 10.174f, 0f, false, true, -3.343f, 0.965f)
                arcToRelative(6.125f, 6.125f, 0f, true, true, -7.028f, -9.343f)
                arcToRelative(6.114f, 6.115f, 0f, false, true, 0.342f, -2.772f)
                close()
                moveToRelative(1.713f, 6.27f)
                arcToRelative(2.284f, 2.284f, 0f, false, false, -2.284f, 2.283f)
                arcToRelative(2.284f, 2.284f, 0f, false, false, 2.284f, 2.284f)
                arcToRelative(2.284f, 2.284f, 0f, false, false, 2.284f, -2.284f)
                arcToRelative(2.284f, 2.284f, 0f, false, false, -2.284f, -2.284f)
                close()
            }
        }.build()
        return _Tauri!!
    }

@Suppress("ObjectPropertyName")
private var _Tauri: ImageVector? = null
