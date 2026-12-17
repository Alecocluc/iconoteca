package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffle24: ImageVector
    get() {
        if (_ArrowShuffle24 != null) {
            return _ArrowShuffle24!!
        }
        _ArrowShuffle24 = ImageVector.Builder(
            name = "ArrowShuffle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.28f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(19.44f, 7f)
                horizontalLineToRelative(-0.19f)
                curveToRelative(-3.92f, 0f, -6.42f, 2.3f, -8.7f, 4.39f)
                lineToRelative(-0.06f, 0.06f)
                curveTo(8.15f, 13.6f, 6.04f, 15.5f, 2.75f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(3.92f, 0f, 6.42f, -2.3f, 8.7f, -4.39f)
                lineToRelative(0.06f, -0.06f)
                curveToRelative(2.34f, -2.15f, 4.45f, -4.05f, 7.74f, -4.05f)
                horizontalLineToRelative(0.19f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveTo(2.75f, 7f)
                curveToRelative(3.25f, 0f, 5.52f, 1.58f, 7.5f, 3.31f)
                lineToRelative(-0.3f, 0.28f)
                lineToRelative(-0.13f, 0.12f)
                lineToRelative(-0.68f, 0.62f)
                curveTo(7.28f, 9.73f, 5.4f, 8.5f, 2.75f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                close()
                moveToRelative(16.5f, 10f)
                curveToRelative(-3.25f, 0f, -5.52f, -1.58f, -7.5f, -3.31f)
                lineToRelative(0.3f, -0.28f)
                lineToRelative(0.13f, -0.12f)
                lineToRelative(0.68f, -0.62f)
                curveToRelative(1.86f, 1.6f, 3.74f, 2.83f, 6.39f, 2.83f)
                horizontalLineToRelative(0.19f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(19.44f, 17f)
                horizontalLineToRelative(-0.19f)
                close()
            }
        }.build()
        return _ArrowShuffle24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle24: ImageVector? = null
