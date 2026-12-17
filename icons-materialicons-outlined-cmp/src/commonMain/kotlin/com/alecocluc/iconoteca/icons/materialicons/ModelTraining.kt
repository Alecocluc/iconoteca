package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ModelTraining: ImageVector
    get() {
        if (_ModelTraining != null) {
            return _ModelTraining!!
        }
        _ModelTraining = ImageVector.Builder(
            name = "ModelTraining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 13.5f)
                curveToRelative(0f, 2f, -2.5f, 3.5f, -2.5f, 5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, -1.5f, -2.5f, -3f, -2.5f, -5f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                close()
                moveToRelative(-2.5f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(21f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(6f, -6.5f)
                curveToRelative(0f, 1.68f, -0.59f, 3.21f, -1.58f, 4.42f)
                lineToRelative(1.42f, 1.42f)
                arcToRelative(8.978f, 8.978f, 0f, false, false, -1f, -12.68f)
                lineToRelative(-1.42f, 1.42f)
                arcTo(6.993f, 6.993f, 0f, false, true, 19f, 13f)
                close()
                moveToRelative(-3f, -8f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(3f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                curveToRelative(0f, 2.23f, 0.82f, 4.27f, 2.16f, 5.84f)
                lineToRelative(1.42f, -1.42f)
                arcTo(6.938f, 6.938f, 0f, false, true, 5f, 13f)
                curveToRelative(0f, -3.86f, 3.14f, -7f, 7f, -7f)
                verticalLineToRelative(3f)
                lineToRelative(4f, -4f)
                close()
            }
        }.build()
        return _ModelTraining!!
    }

@Suppress("ObjectPropertyName")
private var _ModelTraining: ImageVector? = null
