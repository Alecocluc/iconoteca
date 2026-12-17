package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.WorkspacePremium: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-3.31f, 0f, -6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(2.31f, 9.69f)
                lineTo(12f, 11.93f)
                lineToRelative(-2.32f, 1.76f)
                lineToRelative(0.88f, -2.85f)
                lineTo(8.25f, 9f)
                horizontalLineToRelative(2.84f)
                lineTo(12f, 6.19f)
                lineTo(12.91f, 9f)
                horizontalLineToRelative(2.84f)
                lineToRelative(-2.32f, 1.84f)
                lineToRelative(0.88f, 2.85f)
                close()
                moveTo(12f, 19f)
                lineToRelative(-4f, 1.02f)
                verticalLineToRelative(-3.1f)
                curveToRelative(1.18f, 0.68f, 2.54f, 1.08f, 4f, 1.08f)
                reflectiveCurveToRelative(2.82f, -0.4f, 4f, -1.08f)
                verticalLineToRelative(3.1f)
                lineTo(12f, 19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.68f, 13.69f)
                lineTo(12f, 11.93f)
                lineToRelative(2.31f, 1.76f)
                lineToRelative(-0.88f, -2.85f)
                lineTo(15.75f, 9f)
                horizontalLineToRelative(-2.84f)
                lineTo(12f, 6.19f)
                lineTo(11.09f, 9f)
                horizontalLineTo(8.25f)
                lineToRelative(2.31f, 1.84f)
                lineToRelative(-0.88f, 2.85f)
                close()
                moveTo(20f, 10f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                reflectiveCurveToRelative(-8f, 3.58f, -8f, 8f)
                curveToRelative(0f, 2.03f, 0.76f, 3.87f, 2f, 5.28f)
                verticalLineTo(23f)
                lineToRelative(6f, -2f)
                lineToRelative(6f, 2f)
                verticalLineToRelative(-7.72f)
                arcTo(7.96f, 7.96f, 0f, false, false, 20f, 10f)
                close()
                moveToRelative(-8f, -6f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                close()
                moveToRelative(0f, 15f)
                lineToRelative(-4f, 1.02f)
                verticalLineToRelative(-3.1f)
                curveToRelative(1.18f, 0.68f, 2.54f, 1.08f, 4f, 1.08f)
                reflectiveCurveToRelative(2.82f, -0.4f, 4f, -1.08f)
                verticalLineToRelative(3.1f)
                lineTo(12f, 19f)
                close()
            }
        }.build()
        return _WorkspacePremium!!
    }

@Suppress("ObjectPropertyName")
private var _WorkspacePremium: ImageVector? = null
