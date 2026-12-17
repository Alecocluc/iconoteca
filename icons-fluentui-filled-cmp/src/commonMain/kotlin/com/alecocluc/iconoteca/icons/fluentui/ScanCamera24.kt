package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanCamera24: ImageVector
    get() {
        if (_ScanCamera24 != null) {
            return _ScanCamera24!!
        }
        _ScanCamera24 = ImageVector.Builder(
            name = "ScanCamera24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                curveTo(4.56f, 4f, 4f, 4.56f, 4f, 5.25f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(0f, 16f)
                curveTo(4.56f, 20f, 4f, 19.44f, 4f, 18.75f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2.75f)
                curveTo(2f, 20.55f, 3.46f, 22f, 5.25f, 22f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5.25f)
                close()
                moveTo(20f, 5.25f)
                curveTo(20f, 4.56f, 19.44f, 4f, 18.75f, 4f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.75f)
                curveTo(20.55f, 2f, 22f, 3.46f, 22f, 5.25f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.25f)
                close()
                moveTo(18.75f, 20f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.75f)
                close()
                moveTo(12f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-1.15f, -6f)
                curveToRelative(-0.48f, 0f, -0.9f, 0.26f, -1.12f, 0.68f)
                lineTo(9.24f, 9f)
                horizontalLineToRelative(-0.57f)
                curveTo(7.75f, 9f, 7f, 9.6f, 7f, 10.5f)
                verticalLineToRelative(3.86f)
                curveToRelative(0f, 0.9f, 0.75f, 1.64f, 1.67f, 1.64f)
                horizontalLineToRelative(6.66f)
                curveToRelative(0.92f, 0f, 1.67f, -0.73f, 1.67f, -1.64f)
                verticalLineTo(10.5f)
                curveToRelative(0f, -0.9f, -0.75f, -1.5f, -1.67f, -1.5f)
                horizontalLineToRelative(-0.57f)
                lineToRelative(-0.49f, -1.32f)
                arcTo(1.25f, 1.25f, 0f, false, false, 13.15f, 7f)
                horizontalLineToRelative(-2.3f)
                close()
                moveTo(12f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
            }
        }.build()
        return _ScanCamera24!!
    }

@Suppress("ObjectPropertyName")
private var _ScanCamera24: ImageVector? = null
