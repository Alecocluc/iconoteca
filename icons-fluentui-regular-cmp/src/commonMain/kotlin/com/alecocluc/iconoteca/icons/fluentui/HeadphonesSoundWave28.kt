package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesSoundWave28: ImageVector
    get() {
        if (_HeadphonesSoundWave28 != null) {
            return _HeadphonesSoundWave28!!
        }
        _HeadphonesSoundWave28 = ImageVector.Builder(
            name = "HeadphonesSoundWave28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 13f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-12.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, -11f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -3.8f, 4f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineToRelative(3.12f)
                verticalLineToRelative(-2f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, -21f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-8f)
                arcTo(12f, 12f, 0f, false, true, 14f, 2f)
                close()
                moveTo(3.5f, 22f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 24.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(3.5f)
                verticalLineTo(22f)
                close()
                moveTo(22f, 24.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(7f)
                close()
                moveTo(10.25f, 16f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(7.5f, 0f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _HeadphonesSoundWave28!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesSoundWave28: ImageVector? = null
