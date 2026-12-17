package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShortMultiple48: ImageVector
    get() {
        if (_VideoShortMultiple48 != null) {
            return _VideoShortMultiple48!!
        }
        _VideoShortMultiple48 = ImageVector.Builder(
            name = "VideoShortMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.48f, 9.74f)
                arcTo(6.24f, 6.24f, 0f, false, true, 40f, 14.75f)
                verticalLineToRelative(18.5f)
                curveTo(40f, 39.19f, 35.19f, 44f, 29.25f, 44f)
                horizontalLineToRelative(-10.5f)
                arcToRelative(6.24f, 6.24f, 0f, false, true, -5.02f, -2.52f)
                lineToRelative(0.52f, 0.02f)
                horizontalLineToRelative(15f)
                curveToRelative(4.55f, 0f, 8.25f, -3.7f, 8.25f, -8.25f)
                verticalLineToRelative(-23f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, -0.02f, -0.51f)
                close()
                moveTo(29.25f, 4f)
                curveToRelative(3.45f, 0f, 6.25f, 2.8f, 6.25f, 6.25f)
                verticalLineToRelative(23f)
                curveToRelative(0f, 3.45f, -2.8f, 6.25f, -6.25f, 6.25f)
                horizontalLineToRelative(-15f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 33.25f)
                verticalLineToRelative(-23f)
                curveTo(8f, 6.8f, 10.8f, 4f, 14.25f, 4f)
                horizontalLineToRelative(15f)
                close()
                moveToRelative(-15f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(23f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.25f, 37f)
                horizontalLineToRelative(15f)
                arcTo(3.75f, 3.75f, 0f, false, false, 33f, 33.25f)
                verticalLineToRelative(-23f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(17f, 18.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.75f, -2.16f)
                lineToRelative(6.01f, 3.49f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 4.32f)
                lineToRelative(-6f, 3.49f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 25.24f)
                verticalLineToRelative(-6.98f)
                close()
            }
        }.build()
        return _VideoShortMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShortMultiple48: ImageVector? = null
