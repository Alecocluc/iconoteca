package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RatioOneToOne24: ImageVector
    get() {
        if (_RatioOneToOne24 != null) {
            return _RatioOneToOne24!!
        }
        _RatioOneToOne24 = ImageVector.Builder(
            name = "RatioOneToOne24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.17f, -0.62f)
                lineToRelative(-1.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.84f, 1.24f)
                lineToRelative(0.33f, -0.22f)
                verticalLineToRelative(5.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.17f, -0.62f)
                lineToRelative(-1.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.84f, 1.24f)
                lineToRelative(0.33f, -0.22f)
                verticalLineToRelative(5.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(13f, 14f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-1f, -3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _RatioOneToOne24!!
    }

@Suppress("ObjectPropertyName")
private var _RatioOneToOne24: ImageVector? = null
