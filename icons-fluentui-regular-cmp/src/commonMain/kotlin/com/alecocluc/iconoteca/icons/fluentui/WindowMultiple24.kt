package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowMultiple24: ImageVector
    get() {
        if (_WindowMultiple24 != null) {
            return _WindowMultiple24!!
        }
        _WindowMultiple24 = ImageVector.Builder(
            name = "WindowMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 6.01f)
                curveToRelative(1.68f, 0.13f, 3f, 1.53f, 3f, 3.24f)
                verticalLineToRelative(8f)
                arcTo(4.75f, 4.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3f)
                horizontalLineToRelative(1.51f)
                curveToRelative(0.12f, 0.85f, 0.85f, 1.5f, 1.73f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.88f, -0.65f, -1.6f, -1.5f, -1.73f)
                verticalLineTo(6.01f)
                close()
                moveTo(14.75f, 2f)
                curveTo(16.55f, 2f, 18f, 3.46f, 18f, 5.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(9.5f)
                close()
                moveTo(3.5f, 14.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(7.25f)
                close()
                moveTo(5.25f, 3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _WindowMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowMultiple24: ImageVector? = null
