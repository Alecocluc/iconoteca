package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScanCamera24: ImageVector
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
                moveTo(5.25f, 3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 17f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveTo(2f, 20.55f, 3.46f, 22f, 5.25f, 22f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(20.5f, 5.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3f)
                curveTo(20.55f, 2f, 22f, 3.46f, 22f, 5.25f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveTo(18.75f, 20.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3f)
                close()
                moveTo(13f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(9.73f, 7.68f)
                curveToRelative(0.21f, -0.42f, 0.64f, -0.68f, 1.12f, -0.68f)
                horizontalLineToRelative(2.3f)
                curveToRelative(0.48f, 0f, 0.9f, 0.26f, 1.12f, 0.68f)
                lineTo(14.76f, 9f)
                horizontalLineToRelative(0.57f)
                curveToRelative(0.92f, 0f, 1.67f, 0.6f, 1.67f, 1.5f)
                verticalLineToRelative(3.86f)
                curveToRelative(0f, 0.9f, -0.75f, 1.64f, -1.67f, 1.64f)
                horizontalLineTo(8.67f)
                curveTo(7.75f, 16f, 7f, 15.27f, 7f, 14.36f)
                verticalLineTo(10.5f)
                curveTo(7f, 9.6f, 7.75f, 9f, 8.67f, 9f)
                horizontalLineToRelative(0.57f)
                lineToRelative(0.49f, -1.32f)
                close()
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _ScanCamera24!!
    }

@Suppress("ObjectPropertyName")
private var _ScanCamera24: ImageVector? = null
