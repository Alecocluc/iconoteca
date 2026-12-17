package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gas24: ImageVector
    get() {
        if (_Gas24 != null) {
            return _Gas24!!
        }
        _Gas24 = ImageVector.Builder(
            name = "Gas24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.15f, 2.3f)
                curveToRelative(0.14f, -0.19f, 0.36f, -0.3f, 0.6f, -0.3f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(6.5f)
                lineToRelative(-0.01f, 0.12f)
                curveToRelative(0.62f, 0.5f, 1.01f, 1.27f, 1.01f, 2.13f)
                verticalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 19.25f)
                verticalLineTo(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 6f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-0.25f)
                curveTo(7.5f, 4.78f, 6.72f, 4f, 5.75f, 4f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1f)
                curveTo(7.55f, 2.5f, 9f, 3.96f, 9f, 5.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.44f)
                lineToRelative(2.7f, -3.7f)
                close()
                moveToRelative(4.35f, 1.2f)
                horizontalLineToRelative(-3.37f)
                lineTo(12.3f, 6f)
                horizontalLineToRelative(4.95f)
                lineToRelative(0.25f, 0.01f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(-9.28f, 6.72f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineTo(10.94f, 14f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(12f, 15.06f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(13.06f, 14f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(12f, 12.94f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
            }
        }.build()
        return _Gas24!!
    }

@Suppress("ObjectPropertyName")
private var _Gas24: ImageVector? = null
