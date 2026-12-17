package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkOff24: ImageVector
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
                moveTo(17.5f, 18.56f)
                verticalLineToRelative(1.22f)
                lineToRelative(-5.06f, -3.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.88f, 0f)
                lineTo(6.5f, 19.78f)
                verticalLineTo(7.56f)
                lineToRelative(11f, 11f)
                close()
                moveToRelative(0f, -12.31f)
                verticalLineToRelative(8.07f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(6.25f)
                curveTo(19f, 4.45f, 17.55f, 3f, 15.75f, 3f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.6f, 0f, -1.15f, 0.16f, -1.63f, 0.44f)
                lineToRelative(1.13f, 1.13f)
                curveToRelative(0.16f, -0.05f, 0.33f, -0.07f, 0.5f, -0.07f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
            }
        }.build()
        return _BookmarkOff24!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkOff24: ImageVector? = null
