package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WorkspacePremium: ImageVector
    get() {
        if (_WorkspacePremium != null) {
            return _WorkspacePremium!!
        }
        _WorkspacePremium = ImageVector.Builder(
            name = "WorkspacePremium",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.92f, 12.75f)
                lineToRelative(1.08f, -0.82f)
                lineToRelative(1.07f, 0.81f)
                curveToRelative(0.39f, 0.29f, 0.92f, -0.08f, 0.78f, -0.55f)
                lineToRelative(-0.42f, -1.36f)
                lineToRelative(1.2f, -0.95f)
                curveToRelative(0.37f, -0.28f, 0.16f, -0.88f, -0.32f, -0.88f)
                horizontalLineToRelative(-1.4f)
                lineToRelative(-0.43f, -1.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.95f, 0f)
                lineTo(11.09f, 9f)
                horizontalLineTo(9.68f)
                curveToRelative(-0.47f, 0f, -0.68f, 0.6f, -0.31f, 0.89f)
                lineToRelative(1.19f, 0.95f)
                lineToRelative(-0.42f, 1.36f)
                curveToRelative(-0.14f, 0.47f, 0.39f, 0.84f, 0.78f, 0.55f)
                close()
                moveTo(6f, 21.61f)
                curveToRelative(0f, 0.68f, 0.67f, 1.16f, 1.32f, 0.95f)
                lineTo(12f, 21f)
                lineToRelative(4.68f, 1.56f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, 1.32f, -0.95f)
                verticalLineToRelative(-6.33f)
                arcTo(7.96f, 7.96f, 0f, false, false, 20f, 10f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                reflectiveCurveToRelative(-8f, 3.58f, -8f, 8f)
                curveToRelative(0f, 2.03f, 0.76f, 3.87f, 2f, 5.28f)
                verticalLineToRelative(6.33f)
                close()
                moveTo(12f, 4f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                close()
            }
        }.build()
        return _WorkspacePremium!!
    }

@Suppress("ObjectPropertyName")
private var _WorkspacePremium: ImageVector? = null
