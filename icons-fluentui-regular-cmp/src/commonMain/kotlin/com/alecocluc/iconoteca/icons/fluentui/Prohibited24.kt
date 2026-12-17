package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Prohibited24: ImageVector
    get() {
        if (_Prohibited24 != null) {
            return _Prohibited24!!
        }
        _Prohibited24 = ImageVector.Builder(
            name = "Prohibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(6.52f, 4.54f)
                lineTo(6.54f, 18.52f)
                arcTo(8.5f, 8.5f, 0f, false, false, 18.51f, 6.55f)
                close()
                moveTo(12f, 3.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -6.52f, 13.96f)
                lineTo(17.46f, 5.48f)
                arcTo(8.47f, 8.47f, 0f, false, false, 12f, 3.5f)
                close()
            }
        }.build()
        return _Prohibited24!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited24: ImageVector? = null
