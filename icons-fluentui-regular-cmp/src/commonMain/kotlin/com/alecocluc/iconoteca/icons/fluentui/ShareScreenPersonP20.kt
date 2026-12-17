package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPersonP20: ImageVector
    get() {
        if (_ShareScreenPersonP20 != null) {
            return _ShareScreenPersonP20!!
        }
        _ShareScreenPersonP20 = ImageVector.Builder(
            name = "ShareScreenPersonP20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(3.6f)
                curveToRelative(-0.26f, -0.4f, -0.6f, -0.72f, -1f, -0.95f)
                verticalLineTo(6.75f)
                curveTo(17f, 5.78f, 16.22f, 5f, 15.25f, 5f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 5f, 3f, 5.78f, 3f, 6.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.75f)
                curveToRelative(-0.22f, 0.3f, -0.38f, 0.63f, -0.45f, 1f)
                horizontalLineToRelative(-6.3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(15.5f, 14f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(2.5f, 0f, 3.5f, -1.25f, 3.5f, -2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.25f, 1f, 2.5f, 3.5f, 2.5f)
                close()
                moveToRelative(-9f, -12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineTo(6.5f)
                close()
                moveTo(8f, 10f)
                horizontalLineTo(7f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ShareScreenPersonP20!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonP20: ImageVector? = null
