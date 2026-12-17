package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CopyArrowRight24: ImageVector
    get() {
        if (_CopyArrowRight24 != null) {
            return _CopyArrowRight24!!
        }
        _CopyArrowRight24 = ImageVector.Builder(
            name = "CopyArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-9f, -3.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.06f)
                curveToRelative(0.17f, 0.5f, 0.39f, 0.97f, 0.66f, 1.42f)
                curveToRelative(-0.23f, 0.05f, -0.47f, 0.08f, -0.72f, 0.08f)
                horizontalLineToRelative(-5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-7.5f)
                curveTo(3f, 8.45f, 4.46f, 7f, 6.25f, 7f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(9.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                curveToRelative(-0.46f, -0.3f, -0.97f, -0.53f, -1.5f, -0.7f)
                verticalLineTo(6.24f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.48f, 0.2f, 0.91f, 0.5f, 1.23f)
                curveToRelative(-0.2f, 0.49f, -0.35f, 1.01f, -0.43f, 1.55f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -1.57f, -2.78f)
                verticalLineToRelative(-7.5f)
                curveTo(9.5f, 4.45f, 10.96f, 3f, 12.75f, 3f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _CopyArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _CopyArrowRight24: ImageVector? = null
