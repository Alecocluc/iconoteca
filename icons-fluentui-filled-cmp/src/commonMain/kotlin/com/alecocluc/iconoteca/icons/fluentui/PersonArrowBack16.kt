package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonArrowBack16: ImageVector
    get() {
        if (_PersonArrowBack16 != null) {
            return _PersonArrowBack16!!
        }
        _PersonArrowBack16 = ImageVector.Builder(
            name = "PersonArrowBack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                curveToRelative(0f, 1.8f, 1.55f, 3.65f, 4.22f, 3.96f)
                arcTo(5.48f, 5.48f, 0f, false, true, 5.6f, 8f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(4.33f, -3.08f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 3.3f, -1.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -3.3f, 1.85f)
                close()
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13f, 12.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.71f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(8.9f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _PersonArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowBack16: ImageVector? = null
