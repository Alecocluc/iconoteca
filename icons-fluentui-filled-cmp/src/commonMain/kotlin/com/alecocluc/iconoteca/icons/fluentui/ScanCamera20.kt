package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanCamera20: ImageVector
    get() {
        if (_ScanCamera20 != null) {
            return _ScanCamera20!!
        }
        _ScanCamera20 = ImageVector.Builder(
            name = "ScanCamera20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(0f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.25f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(12f, -12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.25f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 4.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(-1f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.25f)
                close()
                moveToRelative(-4.25f, -6.2f)
                curveToRelative(0f, 0.69f, -0.56f, 1.24f, -1.25f, 1.24f)
                reflectiveCurveToRelative(-1.25f, -0.55f, -1.25f, -1.23f)
                curveToRelative(0f, -0.68f, 0.56f, -1.23f, 1.25f, -1.23f)
                reflectiveCurveToRelative(1.25f, 0.55f, 1.25f, 1.23f)
                close()
                moveTo(5f, 9.09f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.68f, 0.56f, 1.23f, 1.25f, 1.23f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.55f, 1.25f, -1.23f)
                verticalLineToRelative(-3.7f)
                curveToRelative(0f, -0.67f, -0.56f, -1.22f, -1.25f, -1.22f)
                horizontalLineTo(12.5f)
                lineToRelative(-0.88f, -1.3f)
                arcTo(1.26f, 1.26f, 0f, false, false, 10.58f, 6f)
                horizontalLineTo(9.42f)
                curveToRelative(-0.42f, 0f, -0.8f, 0.2f, -1.04f, 0.55f)
                lineToRelative(-0.88f, 1.3f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 7.85f, 5f, 8.4f, 5f, 9.08f)
                close()
                moveToRelative(5f, -1.23f)
                curveToRelative(1.38f, 0f, 2.5f, 1.1f, 2.5f, 2.46f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -2.5f, 2.46f)
                curveToRelative(-1.38f, 0f, -2.5f, -1.1f, -2.5f, -2.46f)
                arcTo(2.48f, 2.48f, 0f, false, true, 10f, 7.85f)
                close()
            }
        }.build()
        return _ScanCamera20!!
    }

@Suppress("ObjectPropertyName")
private var _ScanCamera20: ImageVector? = null
