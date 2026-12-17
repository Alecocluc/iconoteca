package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonArrowBack28: ImageVector
    get() {
        if (_PersonArrowBack28 != null) {
            return _PersonArrowBack28!!
        }
        _PersonArrowBack28 = ImageVector.Builder(
            name = "PersonArrowBack28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.07f, 24.37f)
                curveToRelative(0.3f, 0.49f, 0.65f, 0.94f, 1.04f, 1.35f)
                curveToRelative(-0.97f, 0.18f, -2f, 0.28f, -3.11f, 0.28f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9.5f)
                curveToRelative(-0.35f, 0.46f, -0.64f, 0.96f, -0.88f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                curveToRelative(0.73f, 0f, 1.42f, -0.05f, 2.07f, -0.13f)
                close()
                moveTo(12f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(15f, 17f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveTo(17.7f, 19f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(17.71f, 20f)
                horizontalLineToRelative(2.54f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 22.75f)
                verticalLineTo(23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20.25f, 19f)
                horizontalLineToRelative(-2.54f)
                close()
            }
        }.build()
        return _PersonArrowBack28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowBack28: ImageVector? = null
