package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle748: ImageVector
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
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(-6.75f, -30f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.94f, 2.07f)
                verticalLineToRelative(0.01f)
                arcToRelative(7.46f, 7.46f, 0f, false, false, -0.24f, 0.3f)
                arcToRelative(40.2f, 40.2f, 0f, false, false, -3.08f, 4.59f)
                arcToRelative(41.8f, 41.8f, 0f, false, false, -4.9f, 13.01f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.45f, -0.46f)
                arcToRelative(44.29f, 44.29f, 0f, false, true, 7.21f, -17.02f)
                horizontalLineTo(17.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _NumberCircle748!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle748: ImageVector? = null
