package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Prohibited12: ImageVector
    get() {
        if (_Prohibited12 != null) {
            return _Prohibited12!!
        }
        _Prohibited12 = ImageVector.Builder(
            name = "Prohibited12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 6f, 1f)
                close()
                moveTo(2f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 6.45f, -3.16f)
                lineTo(2.84f, 8.45f)
                arcTo(3.98f, 3.98f, 0f, false, true, 2f, 6f)
                close()
                moveToRelative(1.55f, 3.16f)
                lineToRelative(5.61f, -5.61f)
                arcToRelative(4f, 4f, 0f, false, true, -5.61f, 5.61f)
                close()
            }
        }.build()
        return _Prohibited12!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited12: ImageVector? = null
