package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Patch24: ImageVector
    get() {
        if (_Patch24 != null) {
            return _Patch24!!
        }
        _Patch24 = ImageVector.Builder(
            name = "Patch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.8f, 3.24f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(-6.57f, 6.55f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.59f)
                lineTo(5.2f, 3.24f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                close()
                moveToRelative(4.4f, 17.52f)
                lineToRelative(-1.5f, -1.5f)
                lineToRelative(6.57f, -6.55f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.59f)
                lineToRelative(-1.97f, 1.96f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                close()
                moveTo(3.24f, 14.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(1.96f, 1.96f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineTo(20.76f, 9.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -4.6f)
                lineTo(18.8f, 3.24f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.6f, 0f)
                lineTo(3.24f, 14.2f)
                close()
                moveTo(12.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(9f, 12.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(3.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(12f, 15.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _Patch24!!
    }

@Suppress("ObjectPropertyName")
private var _Patch24: ImageVector? = null
