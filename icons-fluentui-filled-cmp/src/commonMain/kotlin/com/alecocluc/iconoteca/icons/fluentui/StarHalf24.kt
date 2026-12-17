package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarHalf24: ImageVector
    get() {
        if (_StarHalf24 != null) {
            return _StarHalf24!!
        }
        _StarHalf24 = ImageVector.Builder(
            name = "StarHalf24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.35f)
                curveToRelative(-0.48f, 0f, -0.96f, 0.25f, -1.21f, 0.75f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineTo(12f, 18.86f)
                verticalLineTo(2.35f)
                close()
            }
        }.build()
        return _StarHalf24!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf24: ImageVector? = null
