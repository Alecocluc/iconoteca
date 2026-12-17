package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Prohibited20: ImageVector
    get() {
        if (_Prohibited20 != null) {
            return _Prohibited20!!
        }
        _Prohibited20 = ImageVector.Builder(
            name = "Prohibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-1f, 0f)
                curveToRelative(0f, -1.75f, -0.64f, -3.36f, -1.7f, -4.58f)
                lineToRelative(-9.88f, 9.87f)
                arcTo(7f, 7f, 0f, false, false, 17f, 10f)
                close()
                moveTo(4.7f, 14.58f)
                lineToRelative(9.88f, -9.87f)
                arcToRelative(7f, 7f, 0f, false, false, -9.87f, 9.87f)
                close()
            }
        }.build()
        return _Prohibited20!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited20: ImageVector? = null
