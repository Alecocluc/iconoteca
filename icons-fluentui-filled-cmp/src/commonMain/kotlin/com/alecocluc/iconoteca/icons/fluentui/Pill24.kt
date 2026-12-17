package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pill24: ImageVector
    get() {
        if (_Pill24 != null) {
            return _Pill24!!
        }
        _Pill24 = ImageVector.Builder(
            name = "Pill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.3f, 3.53f)
                arcToRelative(5.07f, 5.07f, 0f, true, true, 7.17f, 7.17f)
                lineToRelative(-9.77f, 9.77f)
                arcToRelative(5.07f, 5.07f, 0f, false, true, -7.18f, -7.17f)
                lineToRelative(9.78f, -9.77f)
                close()
                moveToRelative(6.11f, 1.06f)
                arcToRelative(3.57f, 3.57f, 0f, false, false, -5.05f, 0f)
                lineTo(10f, 8.94f)
                lineTo(15.05f, 14f)
                lineToRelative(4.36f, -4.35f)
                arcToRelative(3.57f, 3.57f, 0f, false, false, 0f, -5.05f)
                close()
                moveToRelative(-8.6f, 13.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(8.3f, 18.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, 0.02f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.04f, 1.08f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(3f, 3f, 0f, false, false, 4.2f, -0.04f)
                lineToRelative(1.44f, -1.44f)
                close()
            }
        }.build()
        return _Pill24!!
    }

@Suppress("ObjectPropertyName")
private var _Pill24: ImageVector? = null
