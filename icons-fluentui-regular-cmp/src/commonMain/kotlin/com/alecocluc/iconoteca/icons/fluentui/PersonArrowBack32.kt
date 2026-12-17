package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonArrowBack32: ImageVector
    get() {
        if (_PersonArrowBack32 != null) {
            return _PersonArrowBack32!!
        }
        _PersonArrowBack32 = ImageVector.Builder(
            name = "PersonArrowBack32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9f)
                arcTo(7f, 7f, 0f, true, true, 8f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 15f, 30f)
                curveToRelative(0.74f, 0f, 1.47f, -0.04f, 2.19f, -0.13f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.68f, -1.88f)
                lineTo(15f, 28f)
                curveToRelative(-2.88f, 0f, -5.43f, -0.74f, -7.24f, -1.9f)
                curveTo(5.94f, 24.96f, 5f, 23.48f, 5f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8.01f)
                curveToRelative(0.25f, -0.71f, 0.6f, -1.38f, 1f, -2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(-1.22f, -10.22f)
                lineToRelative(-1.22f, 1.22f)
                horizontalLineToRelative(2.69f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 23f)
                horizontalLineToRelative(-2.69f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _PersonArrowBack32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowBack32: ImageVector? = null
