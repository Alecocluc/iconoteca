package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Hdr20: ImageVector
    get() {
        if (_Hdr20 != null) {
            return _Hdr20!!
        }
        _Hdr20 = ImageVector.Builder(
            name = "Hdr20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 13.25f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(3f, 6.75f)
                curveTo(3f, 5.78f, 3.78f, 5f, 4.75f, 5f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(1.5f, 0.75f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(5f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(9f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(9.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 12f)
                verticalLineTo(8f)
                close()
                moveToRelative(1f, 3.47f)
                curveToRelative(0.57f, -0.11f, 1f, -0.62f, 1f, -1.22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.6f, -0.43f, -1.1f, -1f, -1.22f)
                verticalLineToRelative(2.95f)
                close()
                moveTo(13f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.87f, 2.72f)
                lineToRelative(0.6f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.36f)
                lineToRelative(-0.63f, -1.68f)
                horizontalLineTo(14f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                close()
                moveToRelative(1f, 1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _Hdr20!!
    }

@Suppress("ObjectPropertyName")
private var _Hdr20: ImageVector? = null
