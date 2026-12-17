package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookmarkOff24: ImageVector
    get() {
        if (_BookmarkOff24 != null) {
            return _BookmarkOff24!!
        }
        _BookmarkOff24 = ImageVector.Builder(
            name = "BookmarkOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.79f, 2.79f)
                verticalLineToRelative(15.18f)
                curveToRelative(0f, 0.6f, 0.68f, 0.96f, 1.18f, 0.6f)
                lineTo(12f, 17.67f)
                lineToRelative(5.81f, 4.18f)
                curveToRelative(0.5f, 0.36f, 1.2f, 0f, 1.2f, -0.6f)
                verticalLineToRelative(-1.19f)
                lineToRelative(1.7f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.07f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(19f, 6.25f)
                verticalLineToRelative(9.57f)
                lineTo(6.62f, 3.44f)
                arcTo(3.24f, 3.24f, 0f, false, true, 8.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveTo(17.55f, 3f, 19f, 4.45f, 19f, 6.25f)
                close()
            }
        }.build()
        return _BookmarkOff24!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkOff24: ImageVector? = null
