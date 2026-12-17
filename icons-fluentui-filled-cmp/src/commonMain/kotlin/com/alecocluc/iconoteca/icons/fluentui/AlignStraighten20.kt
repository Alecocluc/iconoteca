package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlignStraighten20: ImageVector
    get() {
        if (_AlignStraighten20 != null) {
            return _AlignStraighten20!!
        }
        _AlignStraighten20 = ImageVector.Builder(
            name = "AlignStraighten20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.35f, 4.52f)
                arcTo(3f, 3f, 0f, false, false, 3.07f, 8.1f)
                lineToRelative(0.1f, 0.4f)
                horizontalLineToRelative(13f)
                lineToRelative(-0.7f, -3.15f)
                arcToRelative(3f, 3f, 0f, false, false, -3.57f, -2.28f)
                lineTo(5.35f, 4.52f)
                close()
                moveToRelative(-0.82f, 10.13f)
                lineToRelative(-0.7f, -3.15f)
                horizontalLineToRelative(13.01f)
                lineToRelative(0.1f, 0.4f)
                arcToRelative(3f, 3f, 0f, false, true, -2.29f, 3.58f)
                lineTo(8.1f, 16.93f)
                arcToRelative(3f, 3f, 0f, false, true, -3.57f, -2.28f)
                close()
                moveTo(1f, 10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 1f, 10f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 10f)
                close()
                moveToRelative(5.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(4.5f, 0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _AlignStraighten20!!
    }

@Suppress("ObjectPropertyName")
private var _AlignStraighten20: ImageVector? = null
