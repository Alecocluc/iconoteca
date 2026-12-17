package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalkieTalkie20: ImageVector
    get() {
        if (_WalkieTalkie20 != null) {
            return _WalkieTalkie20!!
        }
        _WalkieTalkie20 = ImageVector.Builder(
            name = "WalkieTalkie20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.1f, -0.03f, 0.2f, -0.08f, 0.28f)
                lineTo(14f, 14.65f)
                verticalLineToRelative(1.85f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 16.5f)
                verticalLineToRelative(-1.85f)
                lineToRelative(-1.92f, -2.87f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 11.5f)
                verticalLineToRelative(-7f)
                curveTo(4f, 3.67f, 4.67f, 3f, 5.5f, 3f)
                horizontalLineTo(7f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(7f, 6.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(1f, 6f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _WalkieTalkie20!!
    }

@Suppress("ObjectPropertyName")
private var _WalkieTalkie20: ImageVector? = null
