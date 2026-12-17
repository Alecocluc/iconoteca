package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WalkieTalkie24: ImageVector
    get() {
        if (_WalkieTalkie24 != null) {
            return _WalkieTalkie24!!
        }
        _WalkieTalkie24 = ImageVector.Builder(
            name = "WalkieTalkie24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-1.5f, -8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(0.75f, 4.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(8.75f, 1f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(7.25f)
                curveTo(17.99f, 3f, 19f, 4f, 19f, 5.25f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.19f, -0.07f, 0.37f, -0.2f, 0.5f)
                lineToRelative(-1.3f, 1.42f)
                verticalLineToRelative(3.83f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-3.83f)
                lineTo(5.2f, 14.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 14f)
                verticalLineTo(5.25f)
                curveTo(5f, 4.01f, 6f, 3f, 7.25f, 3f)
                horizontalLineTo(8f)
                verticalLineTo(1.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(6.5f, 5.25f)
                verticalLineToRelative(8.46f)
                lineToRelative(1.3f, 1.4f)
                curveToRelative(0.13f, 0.14f, 0.2f, 0.33f, 0.2f, 0.52f)
                verticalLineToRelative(4.12f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.13f)
                curveToRelative(0f, -0.18f, 0.07f, -0.37f, 0.2f, -0.5f)
                lineToRelative(1.3f, -1.41f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _WalkieTalkie24!!
    }

@Suppress("ObjectPropertyName")
private var _WalkieTalkie24: ImageVector? = null
