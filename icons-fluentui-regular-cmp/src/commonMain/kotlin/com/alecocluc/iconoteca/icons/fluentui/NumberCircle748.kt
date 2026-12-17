package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle748: ImageVector
    get() {
        if (_NumberCircle748 != null) {
            return _NumberCircle748!!
        }
        _NumberCircle748 = ImageVector.Builder(
            name = "NumberCircle748",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(-6.75f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(10.98f)
                arcToRelative(44.29f, 44.29f, 0f, false, false, -7.21f, 17.02f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.46f, 0.46f)
                arcToRelative(41.8f, 41.8f, 0f, false, true, 8.2f, -17.9f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.94f, -2.07f)
                horizontalLineToRelative(-13.5f)
                close()
            }
        }.build()
        return _NumberCircle748!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle748: ImageVector? = null
