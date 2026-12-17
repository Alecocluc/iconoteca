package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MultiselectRtl16: ImageVector
    get() {
        if (_MultiselectRtl16 != null) {
            return _MultiselectRtl16!!
        }
        _MultiselectRtl16 = ImageVector.Builder(
            name = "MultiselectRtl16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.03f, 3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(12.5f, 3.44f)
                lineToRelative(-0.47f, -0.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1f, 1f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(-2f, 11f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.47f, 1.47f)
                lineToRelative(-0.47f, -0.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1f, 1f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
                moveTo(1.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _MultiselectRtl16!!
    }

@Suppress("ObjectPropertyName")
private var _MultiselectRtl16: ImageVector? = null
