package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOneQuarter24: ImageVector
    get() {
        if (_StarOneQuarter24 != null) {
            return _StarOneQuarter24!!
        }
        _StarOneQuarter24 = ImageVector.Builder(
            name = "StarOneQuarter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 6.72f)
                lineToRelative(-0.57f, 1.16f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineToRelative(1.72f, -0.9f)
                verticalLineTo(6.72f)
                close()
            }
        }.build()
        return _StarOneQuarter24!!
    }

@Suppress("ObjectPropertyName")
private var _StarOneQuarter24: ImageVector? = null
