package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabasePerson24: ImageVector
    get() {
        if (_DatabasePerson24 != null) {
            return _DatabasePerson24!!
        }
        _DatabasePerson24 = ImageVector.Builder(
            name = "DatabasePerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 6.5f)
                curveToRelative(0f, 2.2f, -3.58f, 4f, -8f, 4f)
                reflectiveCurveToRelative(-8f, -1.8f, -8f, -4f)
                reflectiveCurveToRelative(3.58f, -4f, 8f, -4f)
                reflectiveCurveToRelative(8f, 1.8f, 8f, 4f)
                close()
                moveToRelative(-2.23f, 4.43f)
                arcTo(15f, 15f, 0f, false, true, 12f, 12f)
                curveToRelative(-2.4f, 0f, -4.63f, -0.48f, -6.33f, -1.33f)
                arcTo(7.61f, 7.61f, 0f, false, true, 4f, 9.55f)
                verticalLineToRelative(8.95f)
                curveToRelative(0f, 2.2f, 3.58f, 4f, 8f, 4f)
                curveToRelative(0.55f, 0f, 1.09f, -0.03f, 1.61f, -0.08f)
                arcToRelative(3.69f, 3.69f, 0f, false, true, -0.61f, -2.05f)
                verticalLineToRelative(-0.1f)
                arcToRelative(2.77f, 2.77f, 0f, false, true, 2.77f, -2.77f)
                horizontalLineToRelative(0.28f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 0.88f, -5.63f)
                curveToRelative(0.4f, -0.2f, 0.73f, -0.52f, 0.84f, -0.94f)
                close()
                moveTo(21f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.94f, 14f, 20.37f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _DatabasePerson24!!
    }

@Suppress("ObjectPropertyName")
private var _DatabasePerson24: ImageVector? = null
