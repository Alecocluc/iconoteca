package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlignStraighten24: ImageVector
    get() {
        if (_AlignStraighten24 != null) {
            return _AlignStraighten24!!
        }
        _AlignStraighten24 = ImageVector.Builder(
            name = "AlignStraighten24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.55f, 5.16f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.47f, 3.88f)
                lineToRelative(0.27f, 1.21f)
                horizontalLineToRelative(16.53f)
                lineToRelative(-1.04f, -4.7f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.88f, -2.47f)
                lineTo(5.55f, 5.16f)
                close()
                moveToRelative(-0.38f, 13.3f)
                lineToRelative(-1.05f, -4.71f)
                horizontalLineToRelative(16.54f)
                lineToRelative(0.27f, 1.21f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.47f, 3.88f)
                lineToRelative(-9.42f, 2.08f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.87f, -2.47f)
                close()
                moveTo(1f, 12f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1f, 12f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 12f)
                close()
                moveToRelative(6.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(19f, 12f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 19f, 12f)
                close()
            }
        }.build()
        return _AlignStraighten24!!
    }

@Suppress("ObjectPropertyName")
private var _AlignStraighten24: ImageVector? = null
