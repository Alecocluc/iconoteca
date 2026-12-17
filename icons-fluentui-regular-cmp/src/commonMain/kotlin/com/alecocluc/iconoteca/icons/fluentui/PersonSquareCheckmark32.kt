package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSquareCheckmark32: ImageVector
    get() {
        if (_PersonSquareCheckmark32 != null) {
            return _PersonSquareCheckmark32!!
        }
        _PersonSquareCheckmark32 = ImageVector.Builder(
            name = "PersonSquareCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(8.8f)
                curveToRelative(-0.55f, -0.6f, -1f, -1.27f, -1.36f, -2f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(7.44f)
                curveToRelative(0.73f, 0.36f, 1.4f, 0.81f, 2f, 1.35f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(14f, 23f)
                curveToRelative(0f, -2.83f, 1.3f, -5.35f, 3.34f, -7f)
                horizontalLineToRelative(-5.91f)
                arcTo(2.43f, 2.43f, 0f, false, false, 9f, 18.43f)
                curveToRelative(0f, 3.02f, 2.15f, 5.2f, 5.1f, 5.86f)
                curveToRelative(-0.07f, -0.42f, -0.1f, -0.85f, -0.1f, -1.29f)
                close()
                moveToRelative(5.75f, -12.25f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -7.5f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 7.5f, 0f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _PersonSquareCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSquareCheckmark32: ImageVector? = null
