package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Listmonk: ImageVector
    get() {
        if (_Listmonk != null) {
            return _Listmonk!!
        }
        _Listmonk = ImageVector.Builder(
            name = "Listmonk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                moveToRelative(0f, 5.1953f)
                arcTo(6.8047f, 6.8047f, 0f, false, true, 18.8047f, 12f)
                arcTo(6.8047f, 6.8047f, 0f, false, true, 12f, 18.8047f)
                arcTo(6.8047f, 6.8047f, 0f, false, true, 5.1953f, 12f)
                arcTo(6.8047f, 6.8047f, 0f, false, true, 12f, 5.1953f)
            }
        }.build()
        return _Listmonk!!
    }

@Suppress("ObjectPropertyName")
private var _Listmonk: ImageVector? = null
