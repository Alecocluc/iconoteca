package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoShort24: ImageVector
    get() {
        if (_VideoShort24 != null) {
            return _VideoShort24!!
        }
        _VideoShort24 = ImageVector.Builder(
            name = "VideoShort24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.75f, 2f)
                curveTo(18.55f, 2f, 20f, 3.46f, 20f, 5.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(-5.44f, 6.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 9.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.31f, 1.25f)
                lineToRelative(3.5f, -2.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.53f)
                lineToRelative(-3.5f, -2.25f)
                close()
            }
        }.build()
        return _VideoShort24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort24: ImageVector? = null
